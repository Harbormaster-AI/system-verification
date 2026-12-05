
using recruitmentBackend.Contracts;
using recruitmentBackend.Domain;

using Microsoft.EntityFrameworkCore;

namespace recruitmentBackend.Persistence;

public class OfferApprovalRepository : IOfferApprovalRepository
{
    private readonly ApplicationDbContext _db;

    public OfferApprovalRepository(ApplicationDbContext db)
    {
        _db = db;
    }

    public async Task<OfferApproval?> GetByIdAsync(Guid id, CancellationToken cancellationToken)
    {
        return await _db.OfferApprovals
            .Include(x => x.Offer)
            .Include(x => x.Approver)
            .FirstOrDefaultAsync(x => x.Id == id, cancellationToken);
    }

    public async Task<IReadOnlyList<OfferApproval>> GetAllAsync(CancellationToken cancellationToken)
    {
        return await _db.OfferApprovals
            .AsNoTracking()
            .Include(x => x.Offer)
            .Include(x => x.Approver)
            .ToListAsync(cancellationToken);
    }

    public async Task AddAsync(OfferApproval offerApproval, CancellationToken cancellationToken)
    {
        _db.OfferApprovals.Add(offerApproval);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task UpdateAsync(OfferApproval offerApproval, CancellationToken cancellationToken)
    {
        _db.OfferApprovals.Update(offerApproval);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task DeleteAsync(OfferApproval offerApproval, CancellationToken cancellationToken)
    {
        _db.OfferApprovals.Remove(offerApproval);
        await _db.SaveChangesAsync(cancellationToken);
    }

}
