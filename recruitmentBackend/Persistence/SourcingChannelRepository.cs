
using recruitmentBackend.Contracts;
using recruitmentBackend.Domain;

using Microsoft.EntityFrameworkCore;

namespace recruitmentBackend.Persistence;

public class SourcingChannelRepository : ISourcingChannelRepository
{
    private readonly ApplicationDbContext _db;

    public SourcingChannelRepository(ApplicationDbContext db)
    {
        _db = db;
    }

    public async Task<SourcingChannel?> GetByIdAsync(Guid id, CancellationToken cancellationToken)
    {
        return await _db.SourcingChannels
            .Include(x => x.Organization)
            .FirstOrDefaultAsync(x => x.Id == id, cancellationToken);
    }

    public async Task<IReadOnlyList<SourcingChannel>> GetAllAsync(CancellationToken cancellationToken)
    {
        return await _db.SourcingChannels
            .AsNoTracking()
            .Include(x => x.Organization)
            .ToListAsync(cancellationToken);
    }

    public async Task AddAsync(SourcingChannel sourcingChannel, CancellationToken cancellationToken)
    {
        _db.SourcingChannels.Add(sourcingChannel);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task UpdateAsync(SourcingChannel sourcingChannel, CancellationToken cancellationToken)
    {
        _db.SourcingChannels.Update(sourcingChannel);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task DeleteAsync(SourcingChannel sourcingChannel, CancellationToken cancellationToken)
    {
        _db.SourcingChannels.Remove(sourcingChannel);
        await _db.SaveChangesAsync(cancellationToken);
    }


    public async Task AddToJobPostingsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.JobPostings
            .Where(jobPosting =>
                request.ChildIds.Contains(jobPosting.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    jobPosting =>
                        EF.Property<Guid?>(
                            jobPosting,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromJobPostingsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.JobPostings
            .Where(jobPosting =>
                request.ChildIds.Contains(jobPosting.Id) &&
                EF.Property<Guid?>(
                    jobPosting,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    jobPosting =>
                        EF.Property<Guid?>(
                            jobPosting,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }

}
