
using recruitmentBackend.Contracts;
using recruitmentBackend.Domain;

using Microsoft.EntityFrameworkCore;

namespace recruitmentBackend.Persistence;

public class ReferralRepository : IReferralRepository
{
    private readonly ApplicationDbContext _db;

    public ReferralRepository(ApplicationDbContext db)
    {
        _db = db;
    }

    public async Task<Referral?> GetByIdAsync(Guid id, CancellationToken cancellationToken)
    {
        return await _db.Referrals
            .Include(x => x.Candidate)
            .Include(x => x.ReferrerEmployee)
            .Include(x => x.ReferrerAgencyRecruiter)
            .FirstOrDefaultAsync(x => x.Id == id, cancellationToken);
    }

    public async Task<IReadOnlyList<Referral>> GetAllAsync(CancellationToken cancellationToken)
    {
        return await _db.Referrals
            .AsNoTracking()
            .Include(x => x.Candidate)
            .Include(x => x.ReferrerEmployee)
            .Include(x => x.ReferrerAgencyRecruiter)
            .ToListAsync(cancellationToken);
    }

    public async Task AddAsync(Referral referral, CancellationToken cancellationToken)
    {
        _db.Referrals.Add(referral);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task UpdateAsync(Referral referral, CancellationToken cancellationToken)
    {
        _db.Referrals.Update(referral);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task DeleteAsync(Referral referral, CancellationToken cancellationToken)
    {
        _db.Referrals.Remove(referral);
        await _db.SaveChangesAsync(cancellationToken);
    }

}
