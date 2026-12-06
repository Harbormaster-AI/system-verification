using assigned.Domain;
using assigned.Contracts;

namespace assigned.Persistence;

public interface IReferralRepository
{
    Task<Referral?> GetByIdAsync(Guid id, CancellationToken cancellationToken);
    Task<IReadOnlyList<Referral>> GetAllAsync(CancellationToken cancellationToken);
    Task AddAsync(Referral referral, CancellationToken cancellationToken);
    Task UpdateAsync(Referral referral, CancellationToken cancellationToken);
    Task DeleteAsync(Referral referral, CancellationToken cancellationToken);


}
